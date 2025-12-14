package com.codesnippet.lombok_demo.model;

import lombok.Value;

@Value
public class ImmutableConfig {

    String url;
    int timeout;

}
