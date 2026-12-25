plugins {
    kotlin("jvm") version "2.5.0"
}

kotlin {
    jvmToolchain(21)
    sourceSets.main {
        kotlin.srcDir("src")
    }
}

// Short names for the example files, so that they can be run from the terminal.
val examples = mapOf(
    "arithmetic" to "AritmetikOperator.AritmetikOperatorlerKt",
    "increment" to "ArttırmaveAzaltmaOperator.ArttirmaAzaltmaOperatoruKt",
    "assignment" to "AtamaOperator.AtamaOperatorleriKt",
    "comparison" to "KarsilastirmaOperator.KarsilastirmaOperatorleriKt",
    "and" to "MantıksalOperator.AndOperatorKt",
    "or" to "MantıksalOperator.OrOperatorKt",
    "not" to "MantıksalOperator.NotOperatorKt",
)

examples.forEach { (name, main) ->
    tasks.register<JavaExec>(name) {
        group = "examples"
        description = "Runs $main"
        classpath = sourceSets.main.get().runtimeClasspath
        mainClass = main
    }
}

tasks.check {
    dependsOn(examples.keys)
}
