package pe.edu.upc.iam.iam_platform.iam.interfaces.rest.resources;

import java.util.List;

public record UserResource(
        Long id,
        String username,
        String name,
        String surname,
        String imgUrl,
        String email,
        Long leaderId,
        Long memberId,
        List<String> roles) {
}
