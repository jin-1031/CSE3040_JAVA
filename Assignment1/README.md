# 1차 과제 | 차량 및 계좌 관리

## 차량 관리

차량의 공통 정보인 제조사, 모델명, 연식은 `Vehicle`에 정의하였다. 이를 상속한 `Car`는 좌석 수를, `Motorcycle`은 사이드카 장착 여부를 별도로 저장한다. 연식의 허용 범위는 1886년부터 2024년까지이며 자동차의 좌석 수는 1개 이상이다.

`VehicleManager`는 등록 순서대로 차량을 저장한다. 제조사와 모델명이 모두 같으면 연식이 달라도 같은 차량으로 간주한다. 이 기준으로 중복 등록을 막고 조회하거나 삭제할 차량을 찾는다.

## 계좌 관리

`BankManager`는 계좌번호로 계좌를 조회한 뒤 해당 계좌의 입출금 메서드를 호출한다. 일반 계좌는 잔액까지만 인출할 수 있다. 당좌 계좌(`CheckingAccount`)는 잔액을 초과하더라도 약정 한도까지 인출할 수 있다.

저축 계좌(`SavingsAccount`)에서 `applyInterest()`를 호출하면 현재 잔액에 이율을 곱해 이자를 계산하고 그 금액을 같은 계좌에 입금한다.

## 실행 방법

`Assignment1` 디렉터리에서 실행한다. 두 프로그램의 진입점이 모두 `Main`이므로 컴파일 결과를 서로 다른 디렉터리에 저장한다.

```sh
javac -encoding UTF-8 -d out/vehicles vehicles/src/*.java vehicles/test/*.java
java -cp out/vehicles Main
java -cp out/vehicles VehicleTest

javac -encoding UTF-8 -d out/bank bank/src/*.java bank/test/*.java
java -cp out/bank Main
java -cp out/bank BankTest
```

## 검증 결과

| 시험 조건 | 실행 결과 |
| --- | --- |
| 제조사와 모델명이 같은 차량을 두 번 등록 | 두 번째 등록에서 예외가 발생하고 최초 등록 차량이 유지되었다. |
| 삭제한 차량을 다시 삭제 | `VehicleNotFoundException`이 발생하였다. |
| 연식을 1885년 또는 2025년으로 변경하거나 좌석 수를 0으로 변경 | 변경 요청을 거부하고 기존 값을 유지하였다. |
| 저축 계좌에 초기 잔액 1,000과 추가 입금액 200을 합산한 뒤 이율 5% 적용 | 이자 60이 입금되어 잔액은 1,260이 되었다. |
| 잔액 500, 초과 인출 한도 200인 당좌 계좌에서 700 인출 후 1 추가 인출 | 첫 인출 후 잔액은 −200이었으며 추가 인출은 거부되었다. |
| 중복 계좌 등록 또는 미등록 계좌 입금 | 각각 `DuplicateAccountException`과 `AccountNotFoundException`이 발생하였다. |
| 입출금액으로 음수, NaN 또는 양의 무한대 입력 | 거래가 거부되었으며 잔액은 변하지 않았다. |
