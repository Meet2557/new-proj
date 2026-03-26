export default function StatusBadge({ status }) {
  const color = status === "DELAYED" ? "#F5A623" : status === "CANCELLED" ? "#D0021B" : "#00A651";
  return <span style={{ background: color, color: "white", padding: "4px 8px", borderRadius: 999 }}>{status}</span>;
}
