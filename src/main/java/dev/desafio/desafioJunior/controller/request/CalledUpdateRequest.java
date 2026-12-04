package dev.desafio.desafioJunior.controller.request;

import dev.desafio.desafioJunior.enums.PriorityEnum;
import dev.desafio.desafioJunior.enums.StatusEnum;

public record CalledUpdateRequest(PriorityEnum priorityEnum,
                                  StatusEnum statusEnum) {
}
