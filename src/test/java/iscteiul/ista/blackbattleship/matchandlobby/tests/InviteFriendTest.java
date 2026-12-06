package iscteiul.ista.blackbattleship.matchandlobby.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.matchandlobby.pages.InviteFriendPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.matchText;
import static com.codeborne.selenide.Condition.text;

/**
 * Testes de aceitação da User Story 9 — Convidar um amigo para jogar.
 *
 * @author Beatriz Afonso (122668)
 */
@Story("US9 — Convidar um amigo para jogar")
public class InviteFriendTest extends BaseTest {

    /**
     * Escolhe jogar com um amigo e verifica que o link de convite tem o formato
     * https://papergames.io/en/r/&lt;código&gt;, que aponta para a sala aberta
     * no browser e que pode ser copiado.
     */
    @Test
    @DisplayName("US9 — O link de convite aponta para a sala criada")
    @Description("Escolhe 'Play with a friend' e verifica o formato do link de convite, a sala para onde aponta e a cópia do link.")
    public void inviteLinkPointsToRoom() {
        InviteFriendPage room = lobby.playWithFriend(NICKNAME);

        room.inviteLink().shouldHave(matchText("^https://papergames\\.io/en/r/\\S+$"));
        room.inviteLink().shouldHave(text("/r/" + room.roomCode()));

        room.copyInviteLink();
        room.inviteLink().shouldHave(cssClass("bounceIn"));
    }
}
