package pe.edu.upc.iam.iam_platform.iam.interfaces.rest.resources;

import java.util.List;

public record SignUpResource(
        String username,
        String name,
        String surname,
        String imgUrl,
        String email,
        String password,
        List<String> roles) {
}

