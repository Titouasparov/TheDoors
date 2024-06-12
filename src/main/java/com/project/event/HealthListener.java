package com.project.event;

public interface HealthListener extends java.util.EventListener{
    public void healthChanged(HealthEvent event);
}
