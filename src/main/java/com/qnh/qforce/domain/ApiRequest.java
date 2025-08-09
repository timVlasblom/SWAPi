package com.qnh.qforce.domain;

import org.springframework.data.annotation.Id;

public record ApiRequest(@Id Integer id, String query) {
}
