package appname.model.rulebasedsystem.rules;

import appname.model.Board;
import appname.model.rulebasedsystem.facts.FactsHandler;

/**
 * <h3>Rule &ndash; abstract base for every AI rule.</h3>
 *
 * <h4>
 *     Each concrete subclass represents one possible course of
 *     action for the AI.<br>
 *     The <em>rule engine</em> (see {@link appname.model.rulebasedsystem.InferenceEngine})
 *     iterates through these rules in priority order.
 *     The first rule whose {@code actionRule} returns {@code true} becomes
 *     the AI's move for that turn.
 * </h4>
 */
public abstract class Rule {

    /**
     * <h3>Apply the rule.</h3>
     *
     * <h4>
     *     Implementations must:
     *     <ol>
     *         <li>Inspect the current {@link Board} state.</li>
     *         <li>Optionally consult facts held in {@link FactsHandler}.</li>
     *         <li>Mutate the {@code Board} by making a legal move <em>if</em>
     *             the rule decides to act.</li>
     *     </ol>
     *     Return value controls rule-engine flow:
     *     <ul>
     *         <li>{@code true} &nbsp;– move performed, rule cycle stops.</li>
     *         <li>{@code false} – rule declined, engine tries next rule.</li>
     *     </ul>
     * </h4>
     *
     * @param factsHandler  current collection of inferred facts
     * @param board         live game board to inspect / mutate
     * @return {@code true} if the rule has executed a move
     */
    public abstract boolean actionRule(FactsHandler factsHandler, Board board);
    public abstract boolean conditionRule(FactsHandler factsHandler);
}
