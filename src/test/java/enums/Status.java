package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum Status {
    OK(200),
    CREATED(201),
    NOT_FOUND(404);

    private final int code;
}
