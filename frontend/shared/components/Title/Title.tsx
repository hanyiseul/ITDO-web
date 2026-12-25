import { ReactNode } from "react";
import "./Title.css"

type TitleProps = {
  h1?: string;
  title: ReactNode;
  desc?: string;
  descPath?: string;
}

const Title = ({h1, title, desc, descPath}: TitleProps) => {
  return (
    <div className="titleWrap">
        {desc && 
          <>
            <div className="descInfo">
          <span className="desc"><span className="textPrimary">{"//"}</span> {desc}</span>
              {descPath &&
                <span className="desc">{descPath}</span>
              }
            </div>
          </>}
        {h1 ? <h1 className="title">{title}</h1> : <p className="title">{title}</p>}
    </div>
  )
}
export default Title