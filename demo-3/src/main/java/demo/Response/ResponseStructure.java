package demo.Response;
	import java.time.LocalDateTime;

	public class ResponseStructure <T>{
	private int statusCode;
	private String msg;
	 private T data;
	 LocalDateTime timedto;
	 public int getStatusCode() {
		return statusCode;
	 }
	 public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	 }
	 public String getMsg() {
		return msg;
	 }
	 public void setMsg(String msg) {
		this.msg = msg;
	 }
	 public T getData() {
		return data;
	 }
	 public void setData(T data) {
		this.data = data;
	 }
	 public LocalDateTime getTimedto() {
		return timedto;
	 }
	 public void setTimedto(LocalDateTime timedto) {
		this.timedto = timedto;
	 }
	}


