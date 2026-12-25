import "./InfoList.css"

type InfoItem = {
  title: string;
  desc: string;
}

type InfoListProps = {
  items: InfoItem[];
};

const InfoList = ({ items }: InfoListProps) => {
  return (
    <dl className="infoList">
      {items.map((item, index) => (
        <div className="info-wrap" key={index}>
          <dt className="info-title">{item.title}</dt>
          <dd className="info-desc">{item.desc}</dd>
        </div>
      ))}
    </dl>
  )
}
export default InfoList