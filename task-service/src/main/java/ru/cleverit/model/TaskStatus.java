package ru.cleverit.model;

import lombok.ToString;

@ToString
public enum TaskStatus {
    TODO, IN_PROGRESS, DONE, BLOCKED
}