<div align="center">

<img src="ticketon/ticketon-frontend/src/assets/logo/ticketon-logo.png" alt="ticketOn" width="320" />

### 🎟️ 공연 티켓 예매 플랫폼, **ticketOn**

KOPIS 공연 데이터를 기반으로 공연 조회부터 좌석 선택 · 결제 · 모바일 티켓 · 입장 확인까지<br/>
티켓 예매의 전 과정을 구현한 웹 서비스입니다.

<br/>

![Java](https://img.shields.io/badge/Java_17-007396?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot_4-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?style=flat-square&logo=springsecurity&logoColor=white)
![JPA](https://img.shields.io/badge/Spring_Data_JPA-59666C?style=flat-square&logo=hibernate&logoColor=white)
![MariaDB](https://img.shields.io/badge/MariaDB-003545?style=flat-square&logo=mariadb&logoColor=white)
<br/>
![React](https://img.shields.io/badge/React_19-61DAFB?style=flat-square&logo=react&logoColor=black)
![Vite](https://img.shields.io/badge/Vite-646CFF?style=flat-square&logo=vite&logoColor=white)
![Zustand](https://img.shields.io/badge/Zustand-443E38?style=flat-square&logo=react&logoColor=white)
![Bootstrap](https://img.shields.io/badge/Bootstrap_5-7952B3?style=flat-square&logo=bootstrap&logoColor=white)
![AWS](https://img.shields.io/badge/AWS-232F3E?style=flat-square&logo=amazonwebservices&logoColor=white)

</div>

<br/>

## 📌 프로젝트 개요

| 항목 | 내용 |
| --- | --- |
| **프로젝트명** | ticketOn (티켓온) |
| **주제** | 공연 티켓 예매 사이트 |
| **기간** | 2026.10 ~ 2026.11 |
| **인원** | 5명 |
| **데이터** | [KOPIS 공연예술통합전산망](https://www.kopis.or.kr) Open API |

> 실제 예매 사이트처럼 **동시에 같은 좌석을 잡는 상황, 결제 검증, 취소 수수료, 부정 예매** 같은 문제를 직접 고민하며 만든 프로젝트입니다.

<br/>

## 👥 팀원 소개

| 이름 | 담당 | 주요 구현 |
| :---: | :---: | --- |
| **곽예림** | 회원 · 인증 | 회원가입/로그인(JWT 쿠키), 이메일·문자 인증, 보안문자, 마이페이지, 관리자 화면 공통 틀 |
| **최현이** | 공연 · 공연장 · 회차 | KOPIS 데이터 적재, 공연 목록/상세/검색, 공연 상태 자동 갱신 | 이벤트 · 쿠폰
| **박지민** | 좌석 · 예매 | 공연장 좌석 배치도, 회차 좌석 선택 · 선점, 예매 생성/취소 |
| **연승혁** | 결제 · 티켓 | 포트원 결제 연동 · 검증, 환불, 모바일 티켓(QR) |
| **정연서** | 관리자 · 운영 · 통합 | 관리자 대시보드 · 매출 통계, 공연/회차/예매 관리, QR 입장 확인, 의심 예매 모니터링, 고객센터(FAQ · 1:1 문의 · 공지), 회원 알림, 통합 테스트 |

<br/>

## ✨ 주요 기능

<details open>
<summary><b>🙋 사용자</b></summary>

- **회원** : 회원가입 · 로그인(JWT + HttpOnly 쿠키), 이메일/문자 인증, 로그인 실패 시 보안문자
- **공연** : KOPIS 기반 공연 목록 · 상세 · 검색, 찜하기
- **예매** : 회차 선택 → 좌석 배치도에서 좌석 선택 · 일정 시간 선점 → 결제
- **결제** : 포트원(PortOne) 결제 + 서버 측 금액 검증, 쿠폰 · 포인트 사용
- **티켓** : QR 모바일 티켓, 예매 내역 · 취소(관람일 기준 취소 수수료 정책)
- **부가** : 이벤트 · 쿠폰, 관람 후 포인트 적립, 알림(공연 리마인더 등), 고객센터

</details>

<details open>
<summary><b>🛠️ 관리자</b></summary>

- **대시보드 · 매출 통계** : 기간별 매출, 운영 지표 차트
- **공연 · 회차 관리** : 공연 등록/수정, 회차 등록 · 일괄 등록, 회차별 좌석 자동 생성 · 등급별 가격
- **회차 취소 + 일괄 환불** : 예매 건별 트랜잭션으로 처리해 재시도해도 중복 환불 없음
- **예매 관리** : 예매 조회 · 관리자 취소/환불
- **입장 확인(검표)** : QR 스캔 입장 처리, 오늘 회차별 입장 명단
- **의심 예매 모니터링** : 다량 예매 · 반복 취소 · 미결제 반복 · 짧은 시간 연속 예매 탐지
- **고객센터** : FAQ · 1:1 문의 답변 · 공지사항, 회원 포인트 지급/회수

</details>

<br/>

## 🏗️ 프로젝트 구조

```
ticketon
└── ticketon
    ├── ticketon-backend         # Spring Boot (kr.co.ticketon)
    │   └── src/main/java/kr/co/ticketon
    │       ├── admin            # 관리자
    │       ├── auth · member    # 인증 · 회원
    │       ├── performance · venue · schedule · seat
    │       ├── booking · payment · ticket
    │       ├── coupon · event · wishlist · notification
    │       ├── support          # 고객센터
    │       └── global           # 공통 설정 · 예외 · 보안 · 스케줄러
    └── ticketon-frontend        # React + Vite
        └── src
            ├── api · services · hooks · context
            ├── components
            └── pages            # admin · auth · performance · seat · payment · ticket ...
```

<br/>

## 🚀 실행 방법

### 0. 준비물

- JDK **17**
- Node.js **20 이상**
- MariaDB (DB 이름 `ticketon`)

### 1. 데이터베이스

```sql
CREATE DATABASE ticketon DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
```

`ddl-auto=none` 이므로 테이블은 자동 생성되지 않습니다. 팀 공유 스키마 SQL을 먼저 실행해 주세요.

### 2. 백엔드

`ticketon/ticketon-backend/.env` 파일을 만들고 값을 채웁니다. (`.gitignore` 처리되어 있어 커밋되지 않습니다)

```properties
# DB
DB_HOST=localhost
DB_USERNAME=root
DB_PASSWORD=

# 보안 · CORS
JWT_SECRET=32자_이상의_임의_문자열
CORS_ALLOWED_ORIGINS=http://localhost:5173

# 외부 API (필요한 기능만)
KOPIS_API_KEY=
PORTONE_API_KEY=
PORTONE_API_SECRET=
MAIL_USERNAME=
MAIL_PASSWORD=
SOLAPI_API_KEY=
SOLAPI_API_SECRET=
SOLAPI_SENDER=

# 최초 실행 시 생성되는 관리자 계정
ADMIN_ID=admin
ADMIN_PASSWORD=
```

```bash
cd ticketon/ticketon-backend
./gradlew bootRun          # Windows: gradlew.bat bootRun
```

- 서버: `http://localhost:8080`
- 상태 확인: `GET /actuator/health` → `{"status":"UP"}`
- 업로드 이미지 경로 기본값: `C:/ticketon-storage/imgs` (`application.properties`의 `custom.upload-path`)

### 3. 프론트엔드

`ticketon/ticketon-frontend/.env.local` (선택, 결제 테스트용)

```properties
VITE_PORTONE_CUSTOMER_CODE=
VITE_PORTONE_CHANNEL_KEY=
```

```bash
cd ticketon/ticketon-frontend
npm install
npm run dev
```

- 접속: `http://localhost:5173`
- `/api`, `/uploads` 요청은 Vite 프록시로 `localhost:8080`에 전달됩니다. (쿠키 인증 때문에 `VITE_API_BASE_URL`은 설정하지 않습니다)

### 4. 배포 (prod)

`SPRING_PROFILES_ACTIVE=prod` 로 실행하면 `application-prod.properties`가 적용됩니다.<br/>
DB · JWT · CORS · 업로드 경로 등은 **기본값 없이 환경변수로만** 받으므로, 값이 빠지면 서버가 시작 단계에서 바로 멈춥니다.

<br/>

<div align="center">

**🎭 ticketOn — 공연의 시작, 티켓온**

</div>
