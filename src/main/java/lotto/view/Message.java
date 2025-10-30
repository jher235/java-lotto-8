package lotto.view;

public enum Message {

    REQUEST_AMOUNT_MESSAGE("구입금액을 입력해 주세요.")

    ;
    private final String displayText;

    Message(String displayText) {
        this.displayText = displayText;
    }

    public String getDisplayText() {
        return displayText;
    }
}
