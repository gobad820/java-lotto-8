# java-lotto-precourse

프리코스 3주차 미션입니다.

## 프로젝트 개요

로또 구매 금액을 입력받아 로또를 발급하고, 당첨 번호와 보너스 번호를 입력받아 당첨 통계 및 수익률을 계산하여 출력하는 프로그램입니다.

## 구현 기능 목록

1. 도메인
    - Lotto
        - [X] 로또 번호를 정렬한다.
    - LottoTicket
        - [X] 알맞은 범위와 개수의 숫자를 선정한다.
        - [X] 올바르지 않은 숫자 범위는 예외 처리한다.
        - [X] 당첨 내역들을 기록한다.
    - LottoMachine
        - [X] 입력된 금액을 전달 받는다.
        - [X] 발매 수를 결정한다.
        - [X] 발매한다.
        - [X] 입력된 금액을 검증한다.
    - Rank
        - [X] 5,4,3,2,1등을 정의한다.
        - [X] 일치하는 공의 개수, 보너스여부, 상금, 메세지 등의 정보를 추가한다.
        - [X] 일치하는 공의 개수와 보녀스 여부를 바탕으로 등수를 결정하는 메서드를 추가한다.
    - NumberMatcher
        - [X] 당첨 번호를 전달받는다.
        - [X] 보너스 번호를 전달받는다.
        - [X] 발매 복표를 조회한다.
        - [X] 전달된 당첨 번호와 복표의 번호를 비교한다.
    - LottoResult
        - [X] 전달 받은 등수를 바탕으로 수익률을 소수점 둘째자리에서 반올림하여 계산한다.
    - LottoController
        - [X] 로또 발매기 시스템을 시작한다.
    - Money
        - [X] 입력받은 돈을 바탕으로 검증한다.
        - [X] 다른 객체에 전달하기 위해 돈에 해당하는 객체를 생성한다.
    - WinningNumber
        - [X] 전달받은 일반 공의 숫자를 추가한다.
        - [X] 전달받은 보너스 공의 숫자를 추가한다.
        - [X] 전달받은 공들을 검증한다.
2. 입력 콘솔
    - [X] 구매 금액을 입력받는다.
    - [X] 당첨 번호를 입력 받는다.
    - [X] 보너스 번호를 입력받는다.
    - [X] 예외 발생 시 다시 입력을 받도록 한다.
    - [X] 숫자가 아닌 경우 예외 처리한다.
    - [X] 음수 또는 0이 들어온 경우 예외 처리한다.

3. 출력 콘솔
    - [X] 전달받은 로또 수량을 출력한다.
    - [X] 전달받은 로또 수량만큼의 로또 번호를 출력한다.
    - [X] 전달받은 당첨 내역을 출력한다.
    - [X] 전달받은 수익률을 출력한다.

4. 예외 처리
    - [X] 구매 금액에서 숫자가 아닌 경우 예외 처리한다.
    - [X] 구매 금액이 정수가 아닌 경우 예외 처리한다.
    - [X] 당첨 번호 입력 시 숫자가 아닌 경우 예외 처리한다.
    - [X] 당첨 번호 입력 시 정수가 아닌 경우 예외 처리한다.
    - [X] 당첨 번호 입력 시 다른 쉼표를 제외한 다른 문자열이 들어올 경우 예외 처리한다.
    - [X] 보너스 번호 입력 시 숫자가 아닌 경우 예외 처리한다.
    - [X] 보너스 번호 입력 시 정수가 아닌 경우 예외 처리한다.
    - [X] 구매 금액이 1000원으로 떨어지지 않는 경우 예외 처리한다.
    - [X] 구매 금액이 음수이거나 0인 경우 예외 처리한다.
    - [X] 당첨 번호 입력 시 음수 또는 0이 포함된 경우 예외처리한다.
    - [X] 보너스 번호 입력 시 음수 또는 0이 포함된 경우 예외처리한다.
    - [X] 보너스 번호 입력 시 정수가 여러개 입력 될 시 예외 처리한다.

## 시퀀스 다이어그램

```mermaid
sequenceDiagram
    participant User
    participant Application
    participant LottoController
    participant InputView
    participant OutputView
    participant Money
    participant LottoMachine
    participant LottoTicket
    participant Lotto
    participant WinningNumber
    participant NumberMatcher
    participant Rank
    participant LottoResult

    Application->>LottoController: new LottoController()
    Application->>LottoController: run()
    activate LottoController

    %% 1. 로또 구매
    LottoController->>InputView: readPurchaseAmount()
    activate InputView
    InputView->>User: "구입금액을 입력해 주세요."
    User-->>InputView: "8000" (Console.readLine)
    InputView->>InputView: validateNotEmpty("8000")
    InputView->>InputView: validateNumeric("8000")
    InputView->>InputView: validatePositive("8000")
    InputView->>InputView: validateMultipleOfThousand(8000)
    InputView-->>LottoController: 8000
    deactivate InputView

    LottoController->>Money: new Money(8000)
    activate Money
    Money->>Money: validatePositive(8000)
    Money->>Money: validateMultipleOfThousand(8000)
    Money-->>LottoController: Money 객체
    deactivate Money

    LottoController->>LottoController: buyLottoTicket(Money)
    activate LottoController
    LottoController->>LottoMachine: new LottoMachine()
    LottoController->>LottoMachine: issue(Money)
    activate LottoMachine
    LottoMachine->>Money: getAmount()
    LottoMachine->>LottoTicket: new LottoTicket(rowNumber=8)
    activate LottoTicket
    LottoTicket->>LottoTicket: addLottoRows()
    loop 8 times
        LottoTicket->>Lotto: new Lotto(randomNumbers)
        activate Lotto
        Lotto->>Lotto: validate(numbers)
        Lotto->>Lotto: sortNumbers(numbers)
        Lotto-->>LottoTicket: Lotto 객체
        deactivate Lotto
    end
    LottoTicket-->>LottoMachine: LottoTicket 객체
    deactivate LottoTicket
    LottoMachine-->>LottoController: LottoTicket 객체
    deactivate LottoMachine
    LottoController-->>LottoController: LottoTicket 객체
    deactivate LottoController

    %% 2. 구매 내역 출력
    LottoController->>LottoTicket: getLottoRows()
    activate LottoTicket
    LottoTicket-->>LottoController: List<Lotto> (Defensive Copy)
    deactivate LottoTicket
    LottoController->>OutputView: printUserLottoList(List<Lotto>)
    activate OutputView
    OutputView->>User: "8개를 구매했습니다."
    OutputView->>User: "[8, 21, 23, 41, 42, 43]"
    OutputView->>User: ... (8줄 출력)
    deactivate OutputView

    %% 3. 당첨 번호 입력
    LottoController->>LottoController: inputWinningNumber()
    activate LottoController
    LottoController->>InputView: readWinningNumbers()
    activate InputView
    InputView->>User: "당첨 번호를 입력해 주세요."
    User-->>InputView: "1,2,3,4,5,6"
    InputView-->>LottoController: List<Integer>
    deactivate InputView

    LottoController->>InputView: readBonusNumber()
    activate InputView
    InputView->>User: "보너스 번호를 입력해 주세요."
    User-->>InputView: "7"
    InputView-->>LottoController: 7
    deactivate InputView

    LottoController->>WinningNumber: new WinningNumber(List[1,2,3,4,5,6,7])
    activate WinningNumber
    WinningNumber->>WinningNumber: validate(balls)
    WinningNumber-->>LottoController: WinningNumber 객체
    deactivate WinningNumber
    LottoController-->>LottoController: WinningNumber 객체
    deactivate LottoController

    %% 4. 당첨 통계 계산
    LottoController->>NumberMatcher: new NumberMatcher()
    LottoController->>LottoController: matchRank(ticket, matcher, winningNum)
    activate LottoController
    LottoController->>Rank: values()
    LottoController->>LottoTicket: getLottoRows()
    loop for each Lotto in LottoTicket
        LottoController->>NumberMatcher: match(lotto, winningNum)
        activate NumberMatcher
        NumberMatcher->>NumberMatcher: countMatches(lotto, winningNum)
        NumberMatcher->>NumberMatcher: checkBonusBall(lotto, winningNum)
        NumberMatcher->>Rank: of(matchCount, hasBonus)
        activate Rank
        Rank-->>NumberMatcher: Rank 객체 (e.g., FIFTH)
        deactivate Rank
        NumberMatcher-->>LottoController: Rank 객체
        deactivate NumberMatcher
    end
    LottoController-->>LottoController: Map<Rank, Integer> (통계 맵)
    deactivate LottoController

    %% 5. 최종 결과 출력
    LottoController->>LottoController: printWinningResult(ranks, 8000)
    activate LottoController
    LottoController->>Money: getAmount()
    LottoController->>LottoResult: new LottoResult(ranks, 8000)
    activate LottoResult
    LottoResult-->>LottoController: LottoResult 객체
    deactivate LottoResult

    LottoController->>OutputView: printWinningList(ranks)
    activate OutputView
    OutputView->>User: "당첨 통계"
    OutputView->>User: "3개 일치 (5,000원) - 1개"
    OutputView->>User: ... (모든 등수 출력)
    deactivate OutputView

    LottoController->>LottoResult: calculateProfit()
    activate LottoResult
    LottoResult->>LottoResult: calculateAllPrize()
    LottoResult->>LottoResult: getFormattedProfitRate()
    LottoResult-->>LottoController: "62.5%"
    deactivate LottoResult
    
    LottoController->>OutputView: printPrizes("62.5%")
    activate OutputView
    OutputView->>User: "총 수익률은 62.5%입니다."
    deactivate OutputView
    
    deactivate LottoController
    
    LottoController-->>Application: (run() 종료)
    deactivate LottoController
```

## 패키지 구조
```

src/
├── main/
│   ├── java/
│       ├── lotto/
│           ├── controller/
│           │   └── LottoController.java
│           ├── domain/
│           │   ├── Lotto.java
│           │   ├── LottoMachine.java
│           │   ├── LottoResult.java
│           │   ├── LottoTicket.java
│           │   ├── Money.java
│           │   ├── NumberMatcher.java
│           │   ├── Rank.java
│           │   └── WinningNumber.java
│           ├── exception/
│           │   └── ErrorCode.java
│           ├── view/
│           │   ├── InputView.java
│           │   └── OutputView.java
│           └── Application.java
├── test/
    ├── java/
        ├── lotto/
            ├── domain/
            │   ├── LottoMachineTest.java
            │   ├── LottoResultTest.java
            │   ├── LottoTest.java
            │   ├── LottoTicketTest.java
            │   ├── MoneyTest.java
            │   ├── NumberMatcherTest.java
            │   ├── RankTest.java
            │   └── WinningNumbersTest.java
            └── ApplicationTest.java
```
