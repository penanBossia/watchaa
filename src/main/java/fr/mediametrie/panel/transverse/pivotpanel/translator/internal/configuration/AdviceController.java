package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.configuration;

import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.ErrorDto;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MissingRequestValueException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MultipartException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;

@Slf4j
@RestControllerAdvice
public class AdviceController {

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public ErrorDto handleException(Exception exception) {
        log.error("An error has occurred", exception);
        return new ErrorDto(HttpStatus.BAD_REQUEST.value(), exception.getCause().getMessage());
    }

    @ExceptionHandler(value = {MissingRequestValueException.class, MissingServletRequestPartException.class, MultipartException.class})
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public ErrorDto handleMissingRequestValueException(Exception exception) {
        log.error("An error has occurred", exception);
        return new ErrorDto(HttpStatus.BAD_REQUEST.value(), exception.getMessage());
    }
}
