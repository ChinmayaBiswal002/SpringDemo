package demo.GlobalException;

public class InvalidId extends RuntimeException{
private String getMsg;

public InvalidId(String getMsg) {
	super();
	this.getMsg = getMsg;
}

public String getGetMsg() {
	return getMsg;
}

public void setGetMsg(String getMsg) {
	this.getMsg = getMsg;
}



	
	
	
	
	
}
