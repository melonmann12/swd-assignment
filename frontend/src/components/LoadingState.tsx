interface Props {
  message?: string;
}

export default function LoadingState({ message = 'Loading…' }: Props) {
  return (
    <div className="state-box state-loading" role="status" aria-live="polite">
      <span className="spinner" aria-hidden="true" />
      <p>{message}</p>
    </div>
  );
}
