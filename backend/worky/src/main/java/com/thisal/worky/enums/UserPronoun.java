package com.thisal.worky.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserPronoun {

    HE_HIM("He/Him"),
    SHE_HER("She/Her"),
    THEY_THEM("They/Them");

    private final String displayName;

}