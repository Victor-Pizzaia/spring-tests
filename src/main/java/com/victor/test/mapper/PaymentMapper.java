package com.victor.test.mapper;

import com.victor.test.model.PaymentRequest;
import com.victor.test.model.PaymentResponse;
import com.victor.test.model.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    @Mapping(target = "status", constant = "CREATED")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lastModifiedDate", ignore = true)
    Payment paymentRequestToPayment(final PaymentRequest paymentRequest);
    PaymentResponse paymentToPaymentResponse(final Payment paymentSaved);
}
