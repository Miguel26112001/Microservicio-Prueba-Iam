package pe.edu.upc.iam.iam_platform.iam.interfaces.rest.transform;

import pe.edu.upc.iam.iam_platform.iam.domain.model.commands.CreateUserMemberCommand;

public class CreateUserMemberCommandFromResourceAssembler {
    public static CreateUserMemberCommand toCommandFromResource(Long userId) {
        return new CreateUserMemberCommand(userId);
    }
}
