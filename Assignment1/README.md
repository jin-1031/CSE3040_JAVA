# 1차 과제 — 차량 및 계좌 관리

## 차량 관리

`Vehicle`에 제조사, 모델명, 연식을 저장하고 `Car`와 `Motorcycle`에 각각 좌석 수와 사이드카 장착 여부를 추가하였다. 연식은 1886년부터 2024년까지 허용하며 자동차 좌석 수는 1 이상이어야 한다.

`VehicleManager`는 차량을 등록 순서대로 관리한다. 제조사와 모델명 조합을 등록, 조회, 삭제의 기준으로 사용한다. 같은 조합을 다시 등록하면 `DuplicateVehicleException`, 등록되지 않은 차량을 조회하거나 삭제하면 `VehicleNotFoundException`이 발생한다.

## 계좌 관리

`BankManager`는 계좌번호를 키로 사용해 계좌를 조회한다. `SavingsAccount`는 현재 잔액에 이율을 곱한 금액을 입금한다. `CheckingAccount`는 초과 인출 한도까지 음수 잔액을 허용한다. 입출금액이 음수이거나 유한한 수가 아니면 거래를 거부한다.

## 실행 방법

두 프로그램은 각각 `Main` 클래스를 사용하므로 출력 디렉터리를 구분한다. 다음 명령은 `Assignment1`에서 실행한다.

```sh
javac -encoding UTF-8 -d out/vehicles vehicles/src/*.java vehicles/test/*.java
java -cp out/vehicles Main
java -cp out/vehicles VehicleTest

javac -encoding UTF-8 -d out/bank bank/src/*.java bank/test/*.java
java -cp out/bank Main
java -cp out/bank BankTest
```

## 검증 결과

| 항목 | 결과 |
| --- | --- |
| 차량 중복 등록 및 삭제 | 같은 제조사와 모델명의 별도 객체를 거부하고 삭제한 차량의 재삭제 시 예외 발생 |
| 차량 정보 변경 | 연식 범위를 벗어나거나 좌석 수를 0으로 변경하면 기존 값 유지 |
| 저축 계좌 | 잔액 1,000에 200을 입금하고 이율 5%를 적용한 결과 1,260 |
| 당좌 계좌 | 잔액 500, 한도 200에서 700을 인출한 뒤 추가 인출을 거부하고 잔액 −200 유지 |
| 예외 처리 | 중복 계좌, 미등록 계좌, 음수, NaN 및 양의 무한대 입력에 대한 예외 확인 |
