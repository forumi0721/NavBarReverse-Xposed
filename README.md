# NavBarReverse-Xposed

System UI의 3버튼 내비게이션 바에서 뒤로 가기와 최근 앱 버튼의 위치를 교환하는 libxposed 모듈입니다. 홈과 다른 버튼, 버튼 크기는 유지합니다. 지원하지 않는 배치는 변경하지 않습니다.

## 요구 사항 및 사용

- Android 11(API 30) 이상과 libxposed API 102를 지원하는 프레임워크
- Xposed 관리자에서 모듈을 활성화하고 System UI에 적용한 뒤 System UI를 재시작하거나 기기를 재부팅합니다.
- Lenovo TB-J606F의 Android 11 System UI를 기준으로 구현했습니다. 제조사와 OS 버전에 따라 후킹 지점이 다를 수 있습니다.
- 기존 내비게이션 바 리소스 수정과 함께 사용하면 원하는 순서가 아닐 수 있습니다. 기존 수정과 실제 배치를 먼저 확인하세요.

## 빌드

`./gradlew assembleDebug testDebugUnitTest lintDebug`를 실행합니다. 연결 기기의 Android 11 지원을 위해 공통 템플릿의 최소 SDK 33을 30으로 낮췄으며 libxposed API 의존성과 모듈 메타데이터를 추가했습니다.

## 라이선스

Apache License 2.0
