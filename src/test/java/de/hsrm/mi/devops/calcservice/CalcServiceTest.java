package de.hsrm.mi.devops.calcservice;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Disabled;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import de.hsrm.mi.devops.calcservice.services.CalcService;


@SpringBootTest
@Disabled
class CalcServiceTest {
	@Autowired
	CalcService calcService;
	
	@Test
	void testCalc_1_2() {
		String res = calcService.romanListSum("I II");
		assertThat(res).isEqualTo("III");
	}

	@Test
	void testCalc_2_6_17() {
		String res = calcService.romanListSum("II  VI XVII");
		assertThat(res).isEqualTo("XXV");
	}
}
