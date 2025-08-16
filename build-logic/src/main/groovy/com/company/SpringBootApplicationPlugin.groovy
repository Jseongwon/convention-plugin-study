package com.company

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.tasks.testing.Test
import org.gradle.jvm.toolchain.JavaLanguageVersion
import org.springframework.boot.gradle.tasks.bundling.BootJar

class SpringBootAppConventionPlugin implements Plugin<Project> {

    @Override
    void apply(Project project) {
        // 필수 플러그인 적용
        project.pluginManager.apply 'org.springframework.boot'
        project.pluginManager.apply 'io.spring.dependency-management'
        project.pluginManager.apply 'java'

        // 레포지토리 (보수적으로 한 번 더 보장)

        // Java 21 toolchain 통일
        project.extensions.configure(JavaPluginExtension) { JavaPluginExtension ext ->
            ext.toolchain.languageVersion = JavaLanguageVersion.of(21)
        }

        // 테스트: JUnit Platform
        project.tasks.withType(Test).configureEach { Test t ->
            t.useJUnitPlatform()
            t.testLogging { logging ->
                logging.events 'FAILED', 'SKIPPED', 'PASSED'
                logging.exceptionFormat 'full'
            }
        }

        // Spring Boot layered JAR
        project.tasks.named('bootJar', BootJar) { BootJar bootJar ->
            bootJar.layered {
                // enabled = true   // (버전에 따라 제공)
                // application { intoLayer 'spring-boot-loader' }
            }
        }

        // 공통 테스트 의존성(선택) - 버전 고정(플러그인 내부)
        project.dependencies.add('testImplementation', 'org.springframework.boot:spring-boot-starter-test:3.5.4')

        // 필요 시 여기에 Spotless/Jacoco/AnnotationProcessor 등 추가 가능
    }
}