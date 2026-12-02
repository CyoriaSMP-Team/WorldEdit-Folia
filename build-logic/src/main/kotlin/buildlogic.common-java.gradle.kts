import buildlogic.stringyLibs
import buildlogic.getLibrary
import buildlogic.primaryJavaReleaseVersion
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.jvm.toolchain.JavaLanguageVersion

plugins {
    id("eclipse")
    id("idea")
    id("org.enginehub.crankcase.java")
    id("org.enginehub.crankcase.checkstyle")
    id("buildlogic.common")
}

crankcaseJava {
    javaRelease = primaryJavaReleaseVersion
    disabledLints = listOf("processing", "path", "fallthrough", "serial", "overloads")
    disabledErrorprone = listOf(
        // We use reference equality intentionally in several places
        // Perhaps we should consider testing the performance impact of using .equals() instead?
        // Especially for the types that are only compared by reference equality, we could consider
        // removing their .equals() implementations to avoid confusion.
        "ReferenceEquality",
        // We're on JDK 21, so System.console() can still be null
        "SystemConsoleNull",
    )
}

/*
 * The current upstream Piston annotation processor is built for Java 25.
 * Compile with the Java 25 compiler so the processor can load, but retain
 * Java 21 bytecode/API compatibility for the Folia 1.21.11 runtime.
 */
tasks.withType<JavaCompile>().configureEach {
    javaCompiler.set(javaToolchains.compilerFor {
        languageVersion.set(JavaLanguageVersion.of(25))
    })
    options.release.set(primaryJavaReleaseVersion)
}

crankcaseCheckstyle {
    suppressionsFile = rootDir.resolve("config/checkstyle/checkstyle-suppression.xml")
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform {
        includeEngines("junit-jupiter", "jqwik")
    }
}

dependencies {
    "compileOnly"(stringyLibs.getLibrary("jsr305"))
    "testImplementation"(stringyLibs.getLibrary("jqwik"))
    "testImplementation"(platform(stringyLibs.getLibrary("mockito-bom")))
    "testImplementation"(stringyLibs.getLibrary("mockito-core"))
    "testImplementation"(stringyLibs.getLibrary("mockito-junit-jupiter"))
}
