package SystemITR.OmarPerez.Response;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ApiResponse<T>
{
    private boolean success;
    private String message;
    private T data;

    public ApiResponse(T data, String message, boolean success) {
        this.data = data;
        this.message = message;
        this.success = success;
    }

//    public ApiResponse(String message, T data)
//    {
//        this.message = message;
//        this.data = data;
//    }
}
