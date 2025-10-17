package net.worksation.core.common.domain.error

import net.worksation.core.common.data.model.exception.PetsException

interface ErrorHandler {
    fun getError(throwable: Throwable): PetsException
}