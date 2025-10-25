package pe.edu.upc.iam.iam_platform.iam.interfaces.rest.transform;

import pe.edu.upc.iam.iam_platform.iam.domain.model.aggregates.User;
import pe.edu.upc.iam.iam_platform.iam.domain.model.entities.Role;
import pe.edu.upc.iam.iam_platform.iam.interfaces.rest.resources.UserResource;

public class UserResourceFromEntityAssembler {

  public static UserResource toResourceFromEntity(User user) {
    var roles = user.getRoles().stream()
        .map(Role::getStringName)
        .toList();
    /*
    if(user.getLeader() != null) {
      return new UserResource(
              user.getId(),
              user.getUsername(),
              user.getName(),
              user.getSurname(),
              user.getImgUrl(),
              user.getEmail(),
              UserLeaderResourceFromEntityAssembler.toResourceFromEntity(user.getLeader()),
              null,
              roles);
        } else if (user.getMember() != null) {
        return new UserResource(
                user.getId(),
                user.getUsername(),
                user.getName(),
                user.getSurname(),
                user.getImgUrl(),
                user.getEmail(),
                null,
                UserMemberResourceFromEntityAssembler.toResourceFromEntity(user.getMember()),
                roles);
        }else{
          return new UserResource(
                  user.getId(),
                  user.getUsername(),
                  user.getName(),
                  user.getSurname(),
                  user.getImgUrl(),
                  user.getEmail(),
                  null,
                  null,
                  roles);
        }

     */
    Long leaderIdValue = user.getLeaderId() == null ? 0 : user.getLeaderId().value();
    Long memberIdValue = user.getMemberId() == null ? 0 : user.getMemberId().value();

    return new UserResource(
        user.getId(),
        user.getUsername(),
        user.getName(),
        user.getSurname(),
        user.getImgUrl(),
        user.getEmail(),
        leaderIdValue,
        memberIdValue,
        roles
    );
  }
}
