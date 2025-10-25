package pe.edu.upc.iam.iam_platform.iam.domain.services;

import pe.edu.upc.iam.iam_platform.iam.domain.model.commands.SeedRolesCommand;

public interface RoleCommandService {
  void handle(SeedRolesCommand command);
}
