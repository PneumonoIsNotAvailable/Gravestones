pluginManagement {
	repositories {
		maven("https://maven.fabricmc.net/")
		mavenCentral()
		gradlePluginPortal()
		maven("https://maven.kikugie.dev/snapshots") {
			name = "KikuGie Snapshots"
		}
	}
}

plugins {
	id("dev.kikugie.stonecutter") version "0.9.7"
}

stonecutter {
	create(rootProject) {
		fun controlledVersions(vararg versions: String) = versions.forEach {
			val type: String = if (stonecutter.eval(it, ">=26.1")) "noremap" else "remap"
			version(it).buildscript = "build.$type.gradle.kts"
		}

		controlledVersions("1.20", "1.20.2", "1.20.3", "1.20.5", "1.21", "1.21.2", "1.21.4", "1.21.5", "1.21.6", "1.21.9", "1.21.11", "26.1", "26.2", "26.3", "26.4")
		vcsVersion = "26.4"
	}
}

