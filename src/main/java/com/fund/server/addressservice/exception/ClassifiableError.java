package com.fund.server.addressservice.exception;

import com.fund.server.addressservice.domain.enumeration.Outcome;

public interface ClassifiableError {
    Outcome getOutcome();


}
