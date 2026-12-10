package com.esports.tournamentmanager.controller;

public interface ViewDataReceiver<T> {
    void setData(T data);
}