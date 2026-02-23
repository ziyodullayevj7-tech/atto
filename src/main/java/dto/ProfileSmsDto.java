package dto;

import enums.SmsStatus;

public record ProfileSmsDto (
        Long profileId,
        String code,
        SmsStatus status
){
}
