package org.docencia.hotel.mapper.nosql;

import org.docencia.hotel.model.nosql.GuestPreferences;
import org.docencia.hotel.domain.entity.nosql.GuestPreferencesDocument;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GuestPreferencesMapper {

    GuestPreferencesDocument toDocument(GuestPreferences domain);

    GuestPreferences toDomain(GuestPreferencesDocument doc);
}

