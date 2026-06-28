package com.cinebook.pages;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.cinebook.base.BaseTest;

public class SmokeTest extends BaseTest{

	@Test(groups="{smoke}")
	public void verifyAppRunning() {
		String title= driver.getTitle();
		System.out.println(title);
		Assert.assertEquals(title,prop.getProperty(title));
	}
}
