package itmo.semyonhoyrish.dto;

public class UserRegisterResponseDto{

    private boolean success;
    private String data;

    public UserRegisterResponseDto() {}
    public UserRegisterResponseDto(boolean success, String data) {
        this.success = success;
        this.data = data;
    }

    public boolean getSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
}
