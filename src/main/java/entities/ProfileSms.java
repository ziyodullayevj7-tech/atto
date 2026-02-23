package entities;

import enums.SmsStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfileSms extends BaseEntity {
    private Long profileId;
    private String code;
    private SmsStatus status;
}
