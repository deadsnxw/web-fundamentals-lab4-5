package com.example.lab4.graphql;

import graphql.language.StringValue;
import graphql.schema.*;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component("customDateScalar") // <- нова назва Bean
public class DateScalar {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    public GraphQLScalarType build() {
        return GraphQLScalarType.newScalar()
                .name("Date") // <- тут залишаємо "Date", бо це ім'я в GraphQL SDL
                .description("Custom scalar for LocalDate in format yyyy-MM-dd")
                .coercing(new Coercing<LocalDate, String>() {
                    @Override
                    public String serialize(Object dataFetcherResult) throws CoercingSerializeException {
                        if (dataFetcherResult instanceof LocalDate date) {
                            return date.format(FORMATTER);
                        }
                        throw new CoercingSerializeException("Expected a LocalDate object.");
                    }

                    @Override
                    public LocalDate parseValue(Object input) throws CoercingParseValueException {
                        try {
                            return LocalDate.parse(input.toString(), FORMATTER);
                        } catch (Exception e) {
                            throw new CoercingParseValueException("Invalid date format. Expected yyyy-MM-dd");
                        }
                    }

                    @Override
                    public LocalDate parseLiteral(Object input) throws CoercingParseLiteralException {
                        if (input instanceof StringValue stringValue) {
                            return LocalDate.parse(stringValue.getValue(), FORMATTER);
                        }
                        throw new CoercingParseLiteralException("Expected a StringValue.");
                    }
                })
                .build();
    }
}
