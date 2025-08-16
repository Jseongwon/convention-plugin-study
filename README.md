# convention-plugin-study

샘플 앱 모듈: app/build.gradle (Groovy DSL)
``` groovy
plugins {
id 'com.company.spring-boot-app'  // ✅ 우리가 방금 만든 컨벤션 적용
}

group   = 'com.company'
version = '0.0.1-SNAPSHOT'

dependencies {
implementation(libs.spring.boot.starter.web)
testImplementation(libs.spring.boot.starter.test)
}

// (컨벤션에서 JUnitPlatform 설정을 했으므로, 아래는 생략 가능)
// tasks.named('test') { useJUnitPlatform() }
```

멀티모듈이라면 각 모듈의 build.gradle 최상단에 이 플러그인만 붙이면 끝입니다.


