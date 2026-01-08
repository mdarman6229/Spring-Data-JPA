package com.app.raghu;

import java.util.Objects;

import org.springframework.stereotype.Component;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Component
@Setter
@EqualsAndHashCode
public class process {
	
	private String code;
	private Integer port;
	
	@Override
	public int hashCode() {
		return Objects.hash(code, port);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		process other = (process) obj;
		return Objects.equals(code, other.code) && port == other.port;
	}
	
}
