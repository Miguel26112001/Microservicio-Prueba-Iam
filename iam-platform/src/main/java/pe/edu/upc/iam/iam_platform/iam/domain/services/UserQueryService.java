package pe.edu.upc.iam.iam_platform.iam.domain.services;

import pe.edu.upc.iam.iam_platform.iam.domain.model.aggregates.User;
import pe.edu.upc.iam.iam_platform.iam.domain.model.queries.*;

import java.util.List;
import java.util.Optional;

public interface UserQueryService {
  List<User> handle(GetAllUsersQuery query);
  Optional<User> handle(GetUserByIdQuery query);
  Optional<User> handle(GetUserByUsernameQuery query);
  Optional<User> handle(GetUserByMemberId query);
  Optional<User> handle(GetUserByLeaderId query);
}
