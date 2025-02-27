package fr.mediametrie.panel.transverse.pivotpanel.common.chain;

public interface Handler<T> {
  boolean process(T request);
}
