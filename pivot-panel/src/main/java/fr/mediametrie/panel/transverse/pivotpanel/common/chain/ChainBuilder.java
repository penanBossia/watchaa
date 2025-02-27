package fr.mediametrie.panel.transverse.pivotpanel.common.chain;

public final class ChainBuilder<T> {

  public static <T> ChainBuilder<T> chainBuilder() {
    return new ChainBuilder<>();
  }

  private HandlerImpl<T> first;

  private ChainBuilder() {}

  public SuccessorBuilder first(final Handler<T> handler) {
    first = new HandlerImpl<>(handler);
    return new SuccessorBuilder(first);
  }

  @SuppressWarnings("PublicInnerClass")
  public final class SuccessorBuilder {

    private HandlerImpl<T> current;

    private SuccessorBuilder(final HandlerImpl<T> current) {
      this.current = current;
    }

    public SuccessorBuilder next(final Handler<T> next) {
      final HandlerImpl<T> successorWrapper = new HandlerImpl<>(next);
      current.setNext(successorWrapper);
      current = successorWrapper;
      return this;
    }

    public Chainable<T> build() {
      return new ChainableImpl<>(first);
    }
  }

    private record ChainableImpl<T>(Handler<T> first) implements Chainable<T> {

        @Override
        public void process(final T t) {
            first.process(t);
        }
    }

  private static final class HandlerImpl<T> implements Handler<T> {

    private final Handler<T> delegate;
    private Handler<T> next;

    private HandlerImpl(final Handler<T> delegate) {
      this.delegate = delegate;
    }

    private void setNext(final HandlerImpl<T> next) {
      this.next = next;
    }

    @Override
    public boolean process(final T t) {
      return delegate.process(t) || (next != null && next.process(t));
    }
  }
}
