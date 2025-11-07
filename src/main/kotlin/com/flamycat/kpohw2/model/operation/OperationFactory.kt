package com.flamycat.kpohw2.model.operation

import org.springframework.stereotype.Service

@Service
class OperationFactory {
    private fun validate(details: OperationDetails) {
        require(details.amount > 0)
    }

    fun create(details: OperationDetails): Operation {
        validate(details)

        return Operation(details)
    }
}
