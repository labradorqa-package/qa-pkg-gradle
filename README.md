# qa-pkg-gradle

Gradle 작성법별로 분석 결과가 맞는지 확인하는 시드입니다. 폴더마다 독립된 Gradle 프로젝트입니다. 일부러 취약한 버전을 넣었으니 실제 서비스에 쓰지 마세요.

| 폴더 | 확인하는 것 | snakeyaml 버전 |
| --- | --- | --- |
| groovy-dsl | 기본 build.gradle | 1.23 |
| kotlin-dsl | build.gradle.kts | 1.24 |
| variables | 버전을 변수(gradle.properties, ext)로 적음 | 1.25 |
| version-catalog | 버전을 gradle/libs.versions.toml 에 적음 | 1.26 |
| version-conflict | 1.19 를 적었지만 다른 패키지 때문에 1.27 로 올라감 | 1.27 |
| bom-platform | log4j 버전을 BOM 으로 정함 | 1.28 |
| multi-module | app 과 lib 두 모듈로 나뉨 | 1.29 |
| dynamic-lock | `1.+` 로 적고 gradle.lockfile 이 1.30 으로 고정 | 1.30 |

공통으로 log4j-slf4j-impl 2.14.1 과 그 하위 패키지 log4j-core 2.14.1(취약), log4j-api, slf4j-api 가 나오고, commons-lang3 3.18.0, h2 1.4.199(취약)도 나와야 합니다. 테스트용 패키지는 junit 과 hamcrest-core 입니다.

전체 정답은 `expected.json` 에 있고 Gradle 9.4 의 계산 결과와 맞춰 봤습니다. 취약 여부는 2026-12-31 OSV 조회 기준입니다.

    python3 tools/check.py <스캔 결과 zip 또는 libraryOutput.json> [--no-dev]

각 빌드 파일은 `mavenCentral()` 다음에 같은 내용의 공개 미러를 예비로 적어 둡니다. Maven Central 이 막힌 네트워크에서도 하위 의존성까지 받기 위해서이며, 정답은 어느 쪽에서 받아도 같습니다.
