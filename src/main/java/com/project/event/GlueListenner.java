package com.project.event;

public interface GlueListenner extends java.util.EventListener {
    public void glueChanged(GlueEvent event);
}
