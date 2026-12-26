package com.dairydash.dairydash_ai.common.api;
import java.time.Instant;
public class ApiResponse <T>{
	
		private boolean success;
		private String message;
		private T data;
		private Instant timeStamp;
		
		public ApiResponse(Instant timeStamp) {
			super();
			this.timeStamp = Instant.now();
		}

		public ApiResponse(boolean success, String message, T data) {
			super();
			this.success = success;
			this.message = message;
			this.data = data;
			this.timeStamp = Instant.now();
		}

		public boolean isSuccess() {
			return success;
		}

		public void setSuccess(boolean success) {
			this.success = success;
		}

		public String getMessage() {
			return message;
		}

		public void setMessage(String message) {
			this.message = message;
		}

		public T getData() {
			return data;
		}

		public void setData(T data) {
			this.data = data;
		}

		public Instant getTimeStamp() {
			return timeStamp;
		}

		public void setTimeStamp(Instant timeStamp) {
			this.timeStamp = timeStamp;
		}
		
		
}
