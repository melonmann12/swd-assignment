interface Props {
  message: string;
  detail?: string;
}

export default function ErrorState({ message, detail }: Props) {
  return (
    <div className="state-box state-error" role="alert">
      <span className="state-icon" aria-hidden="true">⚠️</span>
      <p className="state-message">{message}</p>
      {detail && <p className="state-detail">{detail}</p>}
    </div>
  );
}
