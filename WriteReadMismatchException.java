/**
 * WriteReadMismatchException is called when an attempt is made to 
 * write or read to a file when the flag is false for that option
 *
 * @version	1.8.0_181
 */
public class WriteReadMismatchException extends Exception{
	public WriteReadMismatchException(){}
	public WriteReadMismatchException(String errorMessage){
		super(errorMessage);
	}
}