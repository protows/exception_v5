package exception.v4.validators;
import exception.v4.exceptions.ValidateException;
import exception.v4.exceptions.ValidateNameException;

public class NameValidator implements IValidator{
    
    @Override
    public void validate(String value) throws ValidateException{
        if(value==null || value.isEmpty()){
            throw new ValidateNameException("Ошибка валидации имени", value);
        }else if(value.isBlank()){
            throw new ValidateNameException("Ошибка - не может быть пустым", value);
        }
    }
}
