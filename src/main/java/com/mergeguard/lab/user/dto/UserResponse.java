package com.mergeguard.lab.user.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UserResponse {

	private Long id;
	private String loginId;
	private String displayName;
	private String profileStatus;
}