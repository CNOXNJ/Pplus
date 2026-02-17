package com.csc.fsg.life.xg.utils;
public class Timer
{
	private long _start;
	public Timer()
	{
		_start = System.currentTimeMillis();
	}
	public long timeSinceStart()
	{
		return System.currentTimeMillis() - _start;
	}
}